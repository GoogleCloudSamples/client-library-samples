# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START cloudsupport_v2beta_caseservice_cases_search]
import sys

import google.api_core.exceptions
from google.cloud import support_v2beta


def search_cases(project_id: str) -> None:
    """Searches support cases under a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID to search cases under.
    """
    client = support_v2beta.CaseServiceClient()

    parent = f"projects/{project_id}"
    query = f'project="projects/{project_id}"'

    # In v2beta, searching cases by project is performed using the query filter
    # rather than passing a project resource name to the parent field.
    request = support_v2beta.SearchCasesRequest(
        query=query,
    )

    try:
        response = client.search_cases(request=request)
        cases = list(response)
        print(f"Cases found for {parent}: {len(cases)}")
        for case in cases:
            print(f"Case name: {case.name}, display name: {case.display_name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the parent resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.PermissionDenied as exc:
        print(
            f"Error: Check that required access permissions are granted for this project: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: SearchCases request failed for {parent}: {exc}",
            file=sys.stderr,
        )
# [END cloudsupport_v2beta_caseservice_cases_search]