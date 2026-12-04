package uk.gov.hmcts.reform.laubackend.cases.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import uk.gov.hmcts.reform.laubackend.cases.dto.ActionLog;
import uk.gov.hmcts.reform.laubackend.cases.dto.SearchLog;
import uk.gov.hmcts.reform.laubackend.cases.exceptions.InvalidRequestException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.CASETYPEID_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.CASE_ACTION_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.CASE_JURISDICTION_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.TIMESTAMP_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.USERID_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.appendExceptionParameter;
import static uk.gov.hmcts.reform.laubackend.cases.utils.InputParamsVerifier.verifyRequestActionParamsConditions;
import static uk.gov.hmcts.reform.laubackend.cases.utils.InputParamsVerifier.verifyRequestSearchParamsConditions;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class InputParamsVerifierPostExceptionTest {

    @Test
    void shouldNotVerifyUserIdForCaseAction() {
        final String userId = RandomStringUtils.insecure().next(65);
        final ActionLog actionLog = new ActionLog(userId,
                null,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsConditions(actionLog));
        assertThat(exception.getMessage()).isEqualTo(appendExceptionParameter(USERID_POST_EXCEPTION_MESSAGE, userId));
    }

    @Test
    void shouldNotVerifyTimestampForCaseAction() {
        final String timestamp = "2021-106-23T22:20:05";
        final ActionLog actionLog = new ActionLog(null,
                null,
                null,
                null,
                null,
                timestamp);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsConditions(actionLog));
        assertThat(exception.getMessage())
            .isEqualTo(appendExceptionParameter(TIMESTAMP_POST_EXCEPTION_MESSAGE, timestamp));
    }

    @Test
    void shouldNotVerifyCaseTypeIdForCaseAction() {
        final String caseTypeId = RandomStringUtils.insecure().next(71, "123456");
        final ActionLog actionLog = new ActionLog(null,
                null,
                null,
                null,
                caseTypeId,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsConditions(actionLog));
        assertThat(exception.getMessage())
            .isEqualTo(appendExceptionParameter(CASETYPEID_POST_EXCEPTION_MESSAGE, caseTypeId));
    }

    @Test
    void shouldNotVerifyCaseJurisdictionIdForCaseAction() {
        final String caseJurisdictionId = RandomStringUtils.insecure().next(71, "123456");
        final ActionLog actionLog = new ActionLog(null,
                null,
                null,
                caseJurisdictionId,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsConditions(actionLog));
        assertThat(exception.getMessage())
            .isEqualTo(appendExceptionParameter(CASE_JURISDICTION_POST_EXCEPTION_MESSAGE, caseJurisdictionId));
    }

    @Test
    void shouldNotVerifyUserIdForCaseSearch() {
        final String userId = RandomStringUtils.insecure().next(65);
        final SearchLog searchLog = new SearchLog(userId, null, null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsConditions(searchLog));
        assertThat(exception.getMessage()).isEqualTo(appendExceptionParameter(USERID_POST_EXCEPTION_MESSAGE, userId));
    }

    @Test
    void shouldNotVerifyActionForCaseAction() {
        final String caseAction = "B";
        final ActionLog actionLog = new ActionLog(null,
                caseAction,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsConditions(actionLog));
        assertThat(exception.getMessage())
            .isEqualTo(appendExceptionParameter(CASE_ACTION_POST_EXCEPTION_MESSAGE, caseAction));
    }
}
