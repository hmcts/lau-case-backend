package uk.gov.hmcts.reform.laubackend.cases.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import uk.gov.hmcts.reform.laubackend.cases.dto.SearchInputParamsHolder;
import uk.gov.hmcts.reform.laubackend.cases.exceptions.InvalidRequestException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.CASEREF_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.TIMESTAMP_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.USERID_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.cases.constants.ExceptionMessageConstants.appendExceptionParameter;
import static uk.gov.hmcts.reform.laubackend.cases.utils.InputParamsVerifier.verifyRequestSearchParamsConditions;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SearchInputParamsVerifierGetExceptionTest {

    @Test
    void shouldNotVerifyUserId() {
        final String userId = RandomStringUtils.insecure().next(65);
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder(userId,
                null,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsConditions(inputParamsHolder));
        assertThat(exception.getMessage()).isEqualTo(appendExceptionParameter(USERID_GET_EXCEPTION_MESSAGE, userId));
    }

    @Test
    void shouldNotVerifyCaseRef() {
        final String caseRef = RandomStringUtils.insecure().next(17, "123456");
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder(null,
                caseRef,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsConditions(inputParamsHolder));
        assertThat(exception.getMessage()).isEqualTo(appendExceptionParameter(CASEREF_GET_EXCEPTION_MESSAGE, caseRef));
    }

    @Test
    void shouldNotVerifyTimestamp() {
        final String timestamp = "2021-106-23T22:20:05";
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder(null,
                null,
                timestamp,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsConditions(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo(appendExceptionParameter(TIMESTAMP_GET_EXCEPTION_MESSAGE, timestamp));
    }
}
