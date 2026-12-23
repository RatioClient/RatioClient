/**
 * Launcher banner and play-section shell, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js module 10194, declared at offset 1828289;
 * exports A = the component, Q = the numeric BLC version enum).
 *
 * The banner <video> elements live in THIS module's render (offsets
 * 1831105 single-fallback banner and 1833205 carousel item map), not in
 * ui-kit 82998 — that module (declared in function form at offset 5511621)
 * is a pure Object.defineProperty re-export barrel for the kit components
 * (DarkModal, Block, Flex, Heading, Button, Icon, ...). The attribution in
 * the round-1/2 docs was imprecise and is corrected in the README.
 *
 * Recovered component semantics:
 * - State pairs: playing I = jsonStorage.get("launcher_play_animation")
 *   (initial), iconState O = !I; slide index L = 0; banners-initialized
 *   _ = false; autoPlayDirection z = "ltr". Banner data comes from the
 *   premium.home slice (module 57141: cd selector, default state
 *   {requesting: false, error: "", news: [], recent: [], active_banners:
 *   []}); processStatus is the 81839 selector.
 * - Mount effect: window.electronMode -> jsonStorage.set("blc3", !1) and
 *   jsonStorage.set("blcVersion", Q.BLC4); play when playing && status
 *   !== RUNNING; registers THREE receives — "window-focus" (lost-focus ->
 *   pause + iconState true, gain-focus -> play + iconState false, both
 *   gated on playing && status !== RUNNING), "minecraft_start" (pause) and
 *   "minecraft_stop" (play when playing) — and removes them on unmount.
 *   These are the bundle's second minecraft_start/stop registrations (the
 *   first pair lives in 41362, src/broker-events.js).
 * - RUNNING effect: status === RUNNING -> playing false, iconState true,
 *   pause, jsonStorage.set("launcher_play_animation", !1).
 * - Toggle (K): status !== RUNNING -> playing = e, iconState = !e, play/
 *   pause, jsonStorage.set("launcher_play_animation", e); otherwise
 *   dispatch showModal("minecraft-running-modal").
 * - Slide change (Z): slideIndex = item, re-apply the animation state
 *   (persist + play/pause) when not RUNNING, direction "ltr" on the first
 *   and "rtl" on the last slide.
 * - Play/pause (X/G): zero banners -> the fallback video ref; otherwise
 *   the current slide's video ref. Every play() is promise-guarded
 *   (.then(() => {}).catch(() => {})); pause() is fire-and-forget.
 * - Element construction (verbatim): both banner kinds render an img/video
 *   pair with alt "launcher-banner", muted, loop, draggable false and
 *   style {zIndex: -1, width: "100%", height: 240, borderRadius: 8,
 *   objectFit: "cover", objectPosition: "top"}; the img is display none
 *   while playing, the video display block. Carousel items add the
 *   gradient overlay (180deg, rgba(0,0,0,0) 62.5% -> #111111), a 32px
 *   title heading, a 14px/400 description heading and a rounded button
 *   (theme "yellow" when button_type === ZJ.SUB else "blue") labeled
 *   "Buy Now" / "Upgrade" / "Learn More" (ZJ = numeric {MICRO: 0, SUB: 1,
 *   OTHER: 2}); banner_url wraps the slide in a target-blank link.
 * - Media selection: banner_img_url / banner_video_url are used as-is when
 *   absolute (/^https?:\/\//) and prefixed with http://localhost:6466/
 *   assets/ otherwise; empty URLs (or ad-free + social mode) fall back to
 *   the static assets. Fallback assets: module 16776 =
 *   n.p + "static/media/play_banner.c6317bb253a8c834f90d.png", module
 *   5709 = n.p + "static/media/play_banner_animated.f86b3f774c915e652418.mp4".
 *   The play/pause overlay icons are inline base64 PNG data URIs (module
 *   42702 shown when paused, offset 6169038; module 90064 shown when
 *   playing, offset 6168707); their binary payloads are runtime data and
 *   are declared as typed constants below without reproduction.
 * - Loaded state: the media block gets className "banner-media-loaded"
 *   once requesting is done and the ref array matches active_banners;
 *   before that a 240px skeleton shimmer renders. Carousel vendor:
 *   alice-carousel (module 53863, 19.4k) with autoplay 15e3 ms, keyboard
 *   navigation, wrap-around prev/next arrows (92451: storeLeftArrow /
 *   storeRightArrow 60px icons) and 70px x 6px dot indicators (92593,
 *   accent color var(--launcher-accent-colour, #1dc3ff)).
 * - The launch container below ("launch-container" class) renders the
 *   version select (11006 F5 -> 34380), the status dropdown (4201) and the
 *   quick-launch slots (11006 Nu -> 55928); those are reconstructed in
 *   src/play-section.js / src/server-list.js and are not duplicated here.
 *
 * Not reconstructed (adjacent surfaces, kept as named gaps): the
 * alice-carousel vendor behaviors beyond the recovered autoplay/wrap-around
 * semantics, the skeleton shimmer presenter (84393) and the settings-page
 * premium banner video (module 71039 offset 1766494, the 708x200
 * "Upgrade Now" video inside the jar-patcher modal — a separate surface).
 */
import { LAUNCHER_STATUS } from './broker-events.js';

/** Module 10194 const P: banner height. */
export const BANNER_HEIGHT_PX = 240;
/** Module 10194 alice-carousel autoPlayInterval. */
export const BANNER_AUTOPLAY_INTERVAL_MS = 15e3;
/** Relative banner media are served by the native core's local server. */
export const BANNER_ASSET_URL_PREFIX = 'http://localhost:6466/assets/';

/** Module 16776: n.p-relative fallback banner image. */
export const BANNER_FALLBACK_IMAGE_MEDIA = 'static/media/play_banner.c6317bb253a8c834f90d.png';
/** Module 5709: n.p-relative fallback banner video. */
export const BANNER_FALLBACK_VIDEO_MEDIA = 'static/media/play_banner_animated.f86b3f774c915e652418.mp4';

/**
 * Play/pause overlay icons: inline base64 PNG data URIs in the bundle.
 * The payloads are runtime binary data (declared, not reproduced).
 */
export const BANNER_ICON_ASSETS = {
  paused: { module: 42702, offset: 6169038, encoding: 'data:image/png;base64' },
  playing: { module: 90064, offset: 6168707, encoding: 'data:image/png;base64' },
};

/** Module 57141 ZJ enum (numeric button types). */
export const BANNER_BUTTON_TYPE = { MICRO: 0, SUB: 1, OTHER: 2 };
/** Button labels by ZJ value (i18n keys are the English strings). */
export const BANNER_BUTTON_LABELS = { [BANNER_BUTTON_TYPE.MICRO]: 'Buy Now', [BANNER_BUTTON_TYPE.SUB]: 'Upgrade', [BANNER_BUTTON_TYPE.OTHER]: 'Learn More' };

/** Module 57141 premium.home default state (AQ reducer default). */
export const HOME_DATA_DEFAULT_STATE = { requesting: false, error: '', news: [], recent: [], active_banners: [] };

/** Recovered media-selection rule (10194 item map). */
export const resolveBannerMedia = (url, fallbackMedia, { adFree = false, publicPath = '' } = {}) => {
  if (!url || adFree) return `${publicPath}${fallbackMedia}`;
  return /^https?:\/\//.test(url) ? url : `${BANNER_ASSET_URL_PREFIX}${url}`;
};

const BANNER_MEDIA_CSS =
  'z-index: -1; width: 100%; height: 240px; border-radius: 8px; object-fit: cover; object-position: top;';
const BANNER_GRADIENT_CSS =
  `top: 0; left: 0; right: 0; bottom: 0; height: 240px; background: linear-gradient(180deg, rgba(0, 0, 0, 0) 62.5%, #111111 100%);`;

/**
 * Verbatim img/video pair construction (10194 fallback banner and slide
 * map). The img is hidden while the animation plays, the video shown.
 */
export const createBannerMediaPair = ({ imageSrc, videoSrc, playing, documentRef = document }) => {
  const img = documentRef.createElement('img');
  img.alt = 'launcher-banner';
  img.src = imageSrc;
  img.draggable = false;
  img.setAttribute('style', `${BANNER_MEDIA_CSS} display: ${playing ? 'none' : 'block'};`);
  const video = documentRef.createElement('video');
  video.muted = true;
  video.loop = true;
  video.draggable = false;
  video.src = videoSrc;
  video.setAttribute('style', `${BANNER_MEDIA_CSS} display: ${playing ? 'block' : 'none'};`);
  return { img, video };
};

export const createBannerController = ({
  bridge,
  storage,
  onModal = () => {},
  onStateChange = () => {},
  processStatus = () => LAUNCHER_STATUS.IDLE,
  publicPath = '',
  hasLauncherApp = () => typeof launcherApp !== 'undefined',
} = {}) => {
  let playing = Boolean(storage.get('launcher_play_animation'));
  let iconInverted = !playing;
  let slideIndex = 0;
  let bannersLoaded = false;
  let direction = 'ltr';
  let banners = [];
  let adFree = false;
  const listeners = new Set();
  const getState = () => ({ playing, iconInverted, slideIndex, bannersLoaded, direction, banners, adFree });
  const emit = () => listeners.forEach((listener) => listener(getState()));

  // The video targets: fallback video when there are no banners, else the
  // current slide's video. Wired by mountBanner via getVideoTarget.
  let getVideoTarget = () => null;

  const play = () => {
    const target = getVideoTarget();
    if (!target) return;
    // Recovered promise guard on every play call.
    Promise.resolve(target.play && target.play()).then(() => {}).catch(() => {});
  };
  const pause = () => {
    const target = getVideoTarget();
    if (target && target.pause) target.pause();
  };

  const applyAnimationState = (state) => {
    playing = state;
    iconInverted = !state;
    if (state) play();
    else pause();
    storage.set('launcher_play_animation', state);
    emit();
  };

  // Recovered K().
  const toggleAnimation = (state) => {
    if (processStatus() !== LAUNCHER_STATUS.RUNNING) applyAnimationState(state);
    else onModal('minecraft-running-modal');
  };

  // Recovered Z().
  const slideTo = (item) => {
    slideIndex = item;
    if (processStatus() !== LAUNCHER_STATUS.RUNNING) applyAnimationState(playing);
    if (item === 0) direction = 'ltr';
    else if (item === banners.length - 1) direction = 'rtl';
    emit();
  };

  // Recovered X()/G() split by the zero-banner case.
  const playCurrent = () => play();
  const pauseCurrent = () => pause();

  // Recovered RUNNING effect.
  const handleProcessStatusRunning = () => {
    playing = false;
    iconInverted = true;
    pause();
    storage.set('launcher_play_animation', false);
    emit();
  };

  const handleWindowFocus = (payload) => {
    if (playing && processStatus() !== LAUNCHER_STATUS.RUNNING) {
      if (payload === 'lost-focus') {
        pause();
        iconInverted = true;
        emit();
      } else if (payload === 'gain-focus') {
        play();
        iconInverted = false;
        emit();
      }
    }
  };

  const handleMinecraftStart = () => pause();
  const handleMinecraftStop = () => {
    if (playing) play();
  };

  // Recovered banners effect (runs when active_banners arrives).
  const setBanners = (list) => {
    banners = list || [];
    if (!bannersLoaded && banners.length > 0) {
      bannersLoaded = true;
      slideTo(0);
    }
    emit();
  };

  const setAdFree = (value) => {
    adFree = value;
    emit();
  };

  /**
   * Recovered mount effect: the jsonStorage writes, the initial play and
   * the three receives; returns the removeListener cleanup.
   */
  const mount = () => {
    if (typeof window !== 'undefined' && window.electronMode) {
      storage.set('blc3', false);
      storage.set('blcVersion', 4);
    }
    if (banners.length > 0) setBanners(banners);
    if (playing && processStatus() !== LAUNCHER_STATUS.RUNNING) play();
    const unsubscribers = [];
    if (hasLauncherApp()) {
      unsubscribers.push(bridge.receive('window-focus', handleWindowFocus));
      unsubscribers.push(bridge.receive('minecraft_start', handleMinecraftStart));
      unsubscribers.push(bridge.receive('minecraft_stop', handleMinecraftStop));
    }
    return () => unsubscribers.forEach((unsubscribe) => unsubscribe());
  };

  return {
    mount,
    slideTo,
    toggleAnimation,
    handleWindowFocus,
    handleMinecraftStart,
    handleMinecraftStop,
    handleProcessStatusRunning,
    setBanners,
    setAdFree,
    playCurrent,
    pauseCurrent,
    setVideoTargetResolver: (resolver) => {
      getVideoTarget = resolver;
    },
    subscribe: (listener) => {
      listeners.add(listener);
      listener(getState());
      return () => listeners.delete(listener);
    },
    getState,
  };
};

/**
 * Plain-DOM rendering of the banner: the fallback pair (zero banners) or
 * the slide list with overlay/controls, mirroring the recovered render.
 * The vendor carousel chrome (alice-carousel 53863) is reduced to the
 * recovered autoplay interval and wrap-around arrows; the overlay icons
 * use the typed constants (their base64 payloads stay un-reproduced, so
 * the overlay falls back to the text glyphs).
 */
export const mountBanner = (root, controller, { processStatus = () => 'IDLE', autoplay = true } = {}) => {
  const container = document.createElement('div');
  container.className = 'banner-shell';
  container.setAttribute('style', 'height: 240px; width: 100%; padding: 0 20px;');

  const mediaBlock = document.createElement('div');
  mediaBlock.setAttribute(
    'style',
    'visibility: hidden; opacity: 0; transition: opacity 0.2s ease-in-out;',
  );

  const slideHost = document.createElement('div');
  slideHost.setAttribute('style', 'overflow: hidden; position: relative;');

  let slides = [];
  let fallbackPair = null;
  let autoplayTimer = null;

  const stopAutoplay = () => {
    if (autoplayTimer) {
      clearInterval(autoplayTimer);
      autoplayTimer = null;
    }
  };
  const startAutoplay = () => {
    if (!autoplay) return;
    stopAutoplay();
    autoplayTimer = setInterval(() => {
      if (processStatus() !== 'RUNNING' && controller.getState().playing) {
        controller.slideTo((controller.getState().slideIndex + 1) % Math.max(slides.length, 1));
      }
    }, BANNER_AUTOPLAY_INTERVAL_MS);
  };

  const buildSlide = (entry, position) => {
    const slide = document.createElement('div');
    slide.setAttribute('style', 'position: relative; width: 100%;');
    const imageSrc = resolveBannerMedia(entry.banner_img_url, BANNER_FALLBACK_IMAGE_MEDIA, {
      adFree: controller.getState().adFree,
      publicPath,
    });
    const videoSrc = resolveBannerMedia(entry.banner_video_url, BANNER_FALLBACK_VIDEO_MEDIA, {
      adFree: controller.getState().adFree,
      publicPath,
    });
    const { img, video } = createBannerMediaPair({
      imageSrc,
      videoSrc,
      playing: controller.getState().playing,
    });
    video.dataset.slidePosition = String(position);
    slide.append(img, video);

    const gradient = document.createElement('div');
    gradient.setAttribute('style', `position: absolute; ${BANNER_GRADIENT_CSS}`);
    slide.appendChild(gradient);

    const copy = document.createElement('div');
    copy.setAttribute(
      'style',
      'position: absolute; top: 120px; transform: translate(0%, -50%); left: 40px; color: white; max-width: 340px; background: transparent;',
    );
    const title = document.createElement('h2');
    title.setAttribute('style', 'font-size: 32px; margin-bottom: 16px; line-height: 110%;');
    title.textContent = entry.banner_title || '';
    const description = document.createElement('p');
    description.setAttribute('style', 'font-size: 14px; font-weight: 400;');
    description.textContent = entry.banner_description || '';
    copy.append(title, description);
    if (entry.button_type !== undefined) {
      const button = document.createElement('button');
      button.className = `btn ${entry.button_type === BANNER_BUTTON_TYPE.SUB ? 'btn-yellow' : 'btn-blue'}`;
      button.setAttribute('style', 'margin-top: 24px; padding: 8px 12px; font-weight: bold; font-size: 14px; border-radius: 9999px;');
      button.textContent = BANNER_BUTTON_LABELS[entry.button_type] || '';
      copy.appendChild(button);
    }
    slide.appendChild(copy);
    // banner_url wraps the slide content in a target-blank link.
    if (entry.banner_url) {
      const link = document.createElement('a');
      link.href = entry.banner_url;
      link.target = '_blank';
      link.rel = 'noopener';
      while (slide.firstChild) link.appendChild(slide.firstChild);
      slide.appendChild(link);
    }
    return slide;
  };

  const render = (state) => {
    // banner-media-loaded marks the requesting-done + refs-matched state.
    mediaBlock.className = state.bannersLoaded || state.banners.length === 0 ? 'banner-media-loaded' : '';
    mediaBlock.setAttribute(
      'style',
      state.bannersLoaded || state.banners.length === 0
        ? 'visibility: visible; opacity: 1; transition: opacity 0.2s ease-in-out;'
        : 'visibility: hidden; opacity: 0; transition: opacity 0.2s ease-in-out;',
    );
    if (state.banners.length === 0) {
      fallbackPair = createBannerMediaPair({
        imageSrc: `${publicPath}${BANNER_FALLBACK_IMAGE_MEDIA}`,
        videoSrc: `${publicPath}${BANNER_FALLBACK_VIDEO_MEDIA}`,
        playing: state.playing,
      });
      fallbackPair.video.dataset.fallback = 'true';
      slideHost.replaceChildren(fallbackPair.img, fallbackPair.video);
      slides = [];
    } else {
      slides = state.banners.map((entry, position) => buildSlide(entry, position));
      slideHost.replaceChildren(...slides);
      slides.forEach((slide, position) => {
        slide.setAttribute('style', `position: relative; width: 100%; display: ${position === state.slideIndex ? 'block' : 'none'};`);
      });
    }
    if (state.playing && (state.banners.length > 1 || state.banners.length === 0)) startAutoplay();
    else stopAutoplay();
    syncVideoVisibility(state);
  };

  const syncVideoVisibility = (state) => {
    const pairs = state.banners.length === 0 && fallbackPair ? [fallbackPair] : slides.map((slide) => ({
      img: slide.querySelector('img'),
      video: slide.querySelector('video'),
    }));
    pairs.forEach((pair, position) => {
      if (!pair.img || !pair.video) return;
      const current = state.banners.length === 0 || position === state.slideIndex;
      pair.img.setAttribute('style', `${BANNER_MEDIA_CSS} display: ${state.playing ? 'none' : current ? 'block' : 'none'};`);
      pair.video.setAttribute('style', `${BANNER_MEDIA_CSS} display: ${state.playing && current ? 'block' : 'none'};`);
    });
  };

  const overlay = document.createElement('button');
  overlay.className = 'banner-animation-toggle';
  overlay.setAttribute(
    'style',
    'position: absolute; left: 30px; top: 10px; background-color: darkgray; color: white; border-radius: 9999px; padding: 16px; cursor: pointer; z-index: 2; font-size: 14px;',
  );
  overlay.addEventListener('click', () => controller.toggleAnimation(!controller.getState().playing));

  const prev = document.createElement('button');
  prev.className = 'banner-arrow banner-arrow-prev';
  prev.setAttribute('aria-label', 'Previous banner');
  prev.addEventListener('click', () => {
    const { slideIndex, banners: list } = controller.getState();
    controller.slideTo(slideIndex === 0 ? list.length - 1 : slideIndex - 1);
  });
  const next = document.createElement('button');
  next.className = 'banner-arrow banner-arrow-next';
  next.setAttribute('aria-label', 'Next banner');
  next.addEventListener('click', () => {
    const { slideIndex, banners: list } = controller.getState();
    controller.slideTo(slideIndex === list.length - 1 ? 0 : slideIndex + 1);
  });
  const arrows = document.createElement('div');
  arrows.setAttribute('style', 'position: absolute; top: 0; bottom: 0; left: 0; right: 0; display: flex; align-items: center; justify-content: space-between; pointer-events: none;');
  for (const arrow of [prev, next]) {
    arrow.setAttribute('style', 'pointer-events: auto; background: rgba(70, 70, 70, 1); color: white; border-radius: 9999px; width: 40px; height: 40px; cursor: pointer;');
  }
  arrows.append(prev, next);

  controller.setVideoTargetResolver(() => {
    const state = controller.getState();
    if (state.banners.length === 0) return fallbackPair ? fallbackPair.video : null;
    const slide = slides[state.slideIndex];
    return slide ? slide.querySelector('video') : null;
  });

  const unsubscribe = controller.subscribe(render);
  render(controller.getState());
  container.append(slideHost, overlay, arrows);
  mediaBlock.appendChild(slideHost);
  container.replaceChildren(mediaBlock, overlay, arrows);
  root.appendChild(container);
  return { unsubscribe, container, overlay, slideHost, getAutoplayTimer: () => autoplayTimer };
};

/**
 * Wire the recovered mount effect into the app window: the banner mounts,
 * registers its three receives (window-focus / minecraft_start /
 * minecraft_stop — the bundle's second registration pair) and reports
 * state changes to the caller.
 */
export const connectBanner = (root, { bridge, storage, onModal, processStatus, publicPath } = {}) => {
  const controller = createBannerController({ bridge, storage, onModal, processStatus, publicPath });
  const view = mountBanner(root, controller, { processStatus });
  const cleanup = controller.mount();
  return { controller, view, cleanup };
};
