/**
 * Recovery of module 32777 (main.a563641a.js) - formatted copy.
 * Server error-message table (export A): ERR_CANT_PARSE and
 * ERR_CANT_CONTACT_MOJANG among ~50 codes; consumed by the register modal
 * (63293) and reconstructed in src/accounts.js.
 */
var webpackModule32777 = {
  32777: (e, t, n) => {
    "use strict";
    n.d(t, { A: () => o });
    var r = n(38516);
    const o = {
      ALREADY_INVITED: r.A.t("User already invited."),
      ALREADY_MEMBER: r.A.t("User is already a member."),
      ALREADY_RANK: r.A.t("The user already has that rank."),
      ALREADY_REPORTED: r.A.t("This user has already been reported."),
      DEFAULT: r.A.t("There was an error performing that request.  Please try again."),
      DUPLICATE_COMMENT: r.A.t("You cannot create 2 comments with the same content."),
      DUPLICATE_TICKET: r.A.t("You cannot create 2 tickets with the same title."),
      ERR_ALREADY_FRIENDS: r.A.t("You are already friends."),
      ERR_ALREADY_REQUESTED: r.A.t("You have already sent a request to this person."),
      ERR_CANNOT_ACCEPT: r.A.t("You can't accept that request."),
      ERR_CANT_CONTACT_MOJANG: r.A.t(
        "Cannot contact the Mojang Authentication Servers. Check Mojang's support portal to verify that they are offline.",
      ),
      ERR_CANT_PARSE: r.A.t(
        "Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.",
      ),
      ERR_INVALID_STATE: r.A.t("Invalid changed state."),
      ERR_INVALID_UUID: r.A.t("Invalid UUID sent to server."),
      ERR_INVALID_UUID_OR_USERNAME: r.A.t("Invalid friend UUID / Username sent to server."),
      ERR_MAX_FRIENDS: r.A.t("You have reached the maximum amount of friends for your rank."),
      ERR_MAX_FRIENDS_OTHER: r.A.t(
        "This user has reached the maximum amount of friends for his rank.",
      ),
      ERR_NO_BIRTHDATE: r.A.t("No birthdate set. (-10)"),
      ERR_NO_PENDING_REQUEST: r.A.t("You have no pending request with this person."),
      ERR_NO_RELATIONSHIP: r.A.t("You have no existing relationship with that player."),
      ERR_PARENT_CONSENT: r.A.t("Parental consent is missing (-11)."),
      ERR_PENDING_DELETION: r.A.t("This account is pending deletion (-13)."),
      ERR_REQUESTS_DISABLED: r.A.t("This user has friend requests disabled."),
      ERR_SELF_RELATION: r.A.t("You can't have any relationship with yourself."),
      ERR_TOO_YOUNG: r.A.t("This user is too young and is awaiting parental consent (-12)."),
      ERR_UNKNOWN: r.A.t("An unknown error occurred."),
      ERR_WAIT_RESEND: r.A.t("You must wait a minute to resend a friend request."),
      EXISTING_TEAM: r.A.t(
        "You can only have one team.  Leave your current team to accept this invite.",
      ),
      FIELD_NOT_CHANGED: r.A.t("The field must have a new value."),
      INVALID_CATEGORY: r.A.t("Invalid category."),
      INVALID_CONTENT: r.A.t("Invalid content."),
      INVALID_NAME: r.A.t("Invalid name."),
      INVALID_RANK: r.A.t("Invalid rank."),
      INVALID_TAG: r.A.t("Invalid tag."),
      NO_CHANGED_FIELDS: r.A.t("At least one field must be changed."),
      NO_INVITE: r.A.t("You do not have an invite to this team."),
      NO_PERMISSION: r.A.t("You do not have permission to do this."),
      NO_REPORT_SELF: r.A.t("You cannot report yourself."),
      NOT_ENOUGH_PLAYERS: r.A.t("Your team does not have enough players for this event."),
      NOT_IN_TEAM: r.A.t("You are not a member of this team."),
      POOL_FULL: r.A.t("Your team is full, remove someone to invite this user."),
      PREMIUM_ONLY: r.A.t("This event is for Lion Plus members only."),
      RANK_FULL: r.A.t("This rank is currently full."),
      RECENTLY_REPORTED: r.A.t("You already reported that user."),
      SAME_CATEGORY: r.A.t("The category is already set to this."),
      SAME_STATUS: r.A.t("The status is already set to this."),
      SELF_TARGET: r.A.t("Cannot change own rank."),
      SAME_TITLE: r.A.t("The title is already set to this."),
      SUPPORT_TITLE_LENGTH: r.A.t("The title must be between 10 and 55 characters."),
      SUPPORT_CONTENT_LENGTH: r.A.t("Content must be at minimum of 20 characters."),
      TARGET_SELF: r.A.t("You cannot perform this action on yourself."),
      TEAM_CAPTAIN: r.A.t(
        "You cannot leave this team as the team captain.  Promote someone else to leave.",
      ),
      TEAM_EDIT_EMPTY_FIELDS: r.A.t("You must fill out at least one of the fields below."),
      TEAM_UNAVAILABLE: r.A.t("This team name / tag is unavailable."),
      TICKET_CLOSED: r.A.t("This ticket has been closed."),
      TOO_MANY_CATEGORY_UPDATES: r.A.t(
        "You are changing the category too often, please slow down.",
      ),
      TOO_MANY_COMMENTS: r.A.t("You are creating too many comments, please slow down."),
      TOO_MANY_STATUS_UPDATES: r.A.t("You are changing the status too often, please slow down."),
      TOO_MANY_REPORTS: r.A.t(
        "You are submitting too many reports, please wait before submitting another.",
      ),
      TOO_MANY_TICKETS: r.A.t("You are creating too many tickets, please slow down."),
      TOO_MANY_TITLE_UPDATES: r.A.t("You are changing the title too often, please slow down."),
      UNKNOWN_PLAYER: r.A.t("Could not find that player, please try again."),
      UNKNOWN_USER: r.A.t("Unknown user."),
      MISSING_DATA: r.A.t("You must enter a username and password"),
      INVALID_HCAPTCHA: r.A.t("Hcaptcha was not submitted properly. (-14)"),
      INVALID_RECAPTCHA: r.A.t("Recaptcha was not submitted properly. (-14)"),
      MISSING_HCAPTCHA: r.A.t("Please complete the hcaptcha. (-15)"),
      MISSING_RECPATCHA: r.A.t("Please complete the recpatcha. (-15)"),
      UNKNOWN: r.A.t("Something has gone wrong. ({code})"),
      TEMP_BLOCKED: r.A.t(
        "You have failed to login too many times. Temporarily blocked. Try again later.",
      ),
      INVALID_LOGIN: r.A.t(
        "Invalid login. Make sure you are entering your Badlion Account details and try again.",
      ),
      NOT_ACTIVE: r.A.t("Email not verified, please check your inbox."),
      TFA_FAILED: r.A.t("Two factor authenticator attempt failed."),
      ERR_AGE_NOT_VERIFIED: r.A.t("Age not verified. (-10)"),
      INVALID_TOKEN_1: r.A.t("Invalid token. (-1)"),
      INVALID_TOKEN_2: r.A.t("Invalid token. (-2)"),
      LOGIN_AGAIN: r.A.t("Please login again. (-13)"),
      USER_NOT_FOUND: r.A.t("User could not be found."),
      INTERNAL_ERROR: r.A.t("Internal error occurred with our services. Please try again later."),
    };
  },
};
