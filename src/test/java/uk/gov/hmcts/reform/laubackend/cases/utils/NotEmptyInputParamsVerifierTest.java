package uk.gov.hmcts.reform.laubackend.cases.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.gov.hmcts.reform.laubackend.cases.constants.AccessRequestType;
import uk.gov.hmcts.reform.laubackend.cases.dto.ActionInputParamsHolder;
import uk.gov.hmcts.reform.laubackend.cases.dto.ActionLog;
import uk.gov.hmcts.reform.laubackend.cases.dto.SearchInputParamsHolder;
import uk.gov.hmcts.reform.laubackend.cases.dto.SearchLog;
import uk.gov.hmcts.reform.laubackend.cases.exceptions.InvalidRequestException;
import uk.gov.hmcts.reform.laubackend.cases.request.AccessRequestGetRequest;
import uk.gov.hmcts.reform.laubackend.cases.request.CaseSearchPostRequest;

import static java.util.Arrays.asList;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static uk.gov.hmcts.reform.laubackend.cases.utils.NotEmptyInputParamsVerifier.verifyIdNotEmpty;
import static uk.gov.hmcts.reform.laubackend.cases.utils.NotEmptyInputParamsVerifier.verifyRequestAccessRequestParamsPresence;
import static uk.gov.hmcts.reform.laubackend.cases.utils.NotEmptyInputParamsVerifier.verifyRequestActionParamsAreNotEmpty;
import static uk.gov.hmcts.reform.laubackend.cases.utils.NotEmptyInputParamsVerifier.verifyRequestSearchParamsAreNotEmpty;

@SuppressWarnings({"PMD.TooManyMethods","PMD.AvoidDuplicateLiterals"})
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class NotEmptyInputParamsVerifierTest {

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForJurisdictionCaseAction() {
        assertDoesNotThrow(() -> verifyRequestActionParamsAreNotEmpty(new ActionInputParamsHolder(
            null,
            null,
            null,
            null,
            RandomStringUtils.insecure().next(71, "123456"),
            "123",
            "456",
            null,
            null)));
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForCaseRefCaseAction() {
        assertDoesNotThrow(() -> verifyRequestActionParamsAreNotEmpty(new ActionInputParamsHolder(null,
                "345",
                null,
                null,
                null,
                "123",
                "456",
                null,
                null)));
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForCaseTypeCaseAction() {
        assertDoesNotThrow(() -> verifyRequestActionParamsAreNotEmpty(new ActionInputParamsHolder(null,
                null,
                "567",
                null,
                null,
                "123",
                "345",
                null,
                null)));
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForActionTypeCaseAction() {
        assertDoesNotThrow(() -> verifyRequestActionParamsAreNotEmpty(new ActionInputParamsHolder(null,
                null,
                null,
                "CREATE",
                null,
                "456",
                "123",
                null,
                null)));
    }

    @Test
    void shouldThrowExceptionWhenStartTimeAndEndTimeProvided() {
        final ActionInputParamsHolder inputParamsHolder = new ActionInputParamsHolder(null,
                null,
                null,
                null,
                null,
                "123",
                "765",
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef, caseTypeId, caseJurisdictionId, "
                + "caseAction) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenStartTimeIsMissing() {
        final ActionInputParamsHolder inputParamsHolder = new ActionInputParamsHolder(null,
                "123",
                null,
                null,
                null,
                null,
                "765",
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef, caseTypeId, caseJurisdictionId, "
                + "caseAction) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenEndTimeIsMissing() {
        final ActionInputParamsHolder inputParamsHolder = new ActionInputParamsHolder(null,
                "123",
                null,
                null,
                null,
                "123",
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef, caseTypeId, caseJurisdictionId, "
                + "caseAction) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenAllParametersAreMissing() {
        final ActionInputParamsHolder inputParamsHolder = new ActionInputParamsHolder(null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef, caseTypeId, caseJurisdictionId, "
                + "caseAction) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenRequestParamsAreEmptyForCaseAction() {
        final ActionInputParamsHolder inputParamsHolder = new ActionInputParamsHolder(null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef, caseTypeId, caseJurisdictionId, "
                + "caseAction) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenPostRequestParamsAreEmptyForCaseAction() {
        final ActionLog actionLog = new ActionLog("1",
                null,
                null,
                "4",
                "5",
                "6");

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestActionParamsAreNotEmpty(actionLog));
        assertThat(exception.getMessage())
            .isEqualTo("You need to populate all required parameters - "
                + "userId: 1, action: null, timestamp: 6");
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForCaseSearch() {
        assertDoesNotThrow(() -> verifyRequestSearchParamsAreNotEmpty(new SearchInputParamsHolder(
            null,
            RandomStringUtils.insecure().next(71, "123456"),
                "123",
                "345",
                null,
                null)));
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyWhenUserIdNotEmpty() {
        assertDoesNotThrow(() -> verifyRequestSearchParamsAreNotEmpty(new SearchInputParamsHolder("123",
                null,
                "123",
                "345",
                null,
                null)));
    }

    @Test
    void shouldThrowExceptionWhenGetRequestParamsWhenStartTimeEndTimeOnlyPresent() {
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder(null,
                null,
                "123",
                "4556",
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenGetRequestParamsWhenEndTimeEndTimeOnlyPresent() {
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder("123",
                null,
                null,
                "4556",
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenGetRequestParamsWhenStartTimeOnlyPresent() {
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder("123",
                null,
                "123",
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenGetRequestParamsAreEmptyForCaseSearch() {
        final SearchInputParamsHolder inputParamsHolder = new SearchInputParamsHolder(null,
                null,
                null,
                null,
                null,
                null);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsAreNotEmpty(inputParamsHolder));
        assertThat(exception.getMessage())
            .isEqualTo("Both startTime and endTime must be present "
                + "and at least one of the parameters (userId, caseRef) must not be empty");
    }

    @Test
    void shouldThrowExceptionWhenRequestParamsAreEmptyForCaseSearch() {
        final SearchLog searchLog = new SearchLog(
            "1",
            asList(RandomStringUtils.insecure().next(16, "123456")),
            null);

        final CaseSearchPostRequest caseSearchPostRequest = new CaseSearchPostRequest();
        caseSearchPostRequest.setSearchLog(searchLog);

        InvalidRequestException exception = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestSearchParamsAreNotEmpty(caseSearchPostRequest));
        assertThat(exception.getMessage())
            .isEqualTo("You need to populate all "
                + "mandatory parameters - userId: 1, timestamp: null");
    }

    @Test
    void shouldVerifyRequestParamsAreNotEmptyForCaseSearchWithMissingCaseRefs() {
        final SearchLog searchLog = new SearchLog("1", null, "2021-08-23T22:20:05.023Z");

        final CaseSearchPostRequest caseSearchPostRequest = new CaseSearchPostRequest();
        caseSearchPostRequest.setSearchLog(searchLog);

        assertDoesNotThrow(() -> verifyRequestSearchParamsAreNotEmpty(caseSearchPostRequest));
    }

    @Test
    void shouldThrowExceptionWhenIdIsNotPresent() {
        InvalidRequestException exception = assertThrows(InvalidRequestException.class, () -> verifyIdNotEmpty(null));
        assertThat(exception.getMessage()).isEqualTo("Id must be present");
    }

    @ParameterizedTest
    @CsvSource({
        "abcd,     ,           ",
        "    , 1234,           ",
        "    ,     , CHALLENGED",
        "abcd, 1234,           ",
        "abcd,     , CHALLENGED",
        "    , 1234, SPECIFIC  ",
        "abcd, 1234, CHALLENGED"
    })
    void shouldVerifyAccessRequestParams1(String caseRef, String userId, AccessRequestType requestType) {
        final AccessRequestGetRequest request = AccessRequestGetRequest.builder()
            .caseRef(caseRef)
            .userId(userId)
            .requestType(requestType)
            .build();
        assertDoesNotThrow(() -> verifyRequestAccessRequestParamsPresence(request));
    }

    @Test
    void shouldThrowIfAllAccessRequestParamsAreEmpty() {
        final AccessRequestGetRequest request = AccessRequestGetRequest.builder().build();
        Throwable thrown = assertThrows(
            InvalidRequestException.class,
            () -> verifyRequestAccessRequestParamsPresence(request));

        assertThat(thrown.getMessage())
            .isEqualTo("At least one of the parameters (userId, caseRef, requestType) must not be empty");

    }
}
