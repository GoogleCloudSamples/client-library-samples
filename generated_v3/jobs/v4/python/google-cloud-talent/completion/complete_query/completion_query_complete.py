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

# [START jobs_v4_completion_complete_query]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.CompletionClient()


def complete_query(project_id: str, tenant_id: str) -> None:
    """Completes a query prefix within a tenant.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated or caller-assigned ID of the tenant.
    """
    tenant = f"projects/{project_id}/tenants/{tenant_id}"
    page_size = 5
    query = "soft"

    request = talent_v4.CompleteQueryRequest(
        tenant=tenant,
        query=query,
        page_size=page_size,
    )

    try:
        response = client.complete_query(request=request)
        for result in response.completion_results:
            print(f"Suggestion: {result.suggestion}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CompleteQuery request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_completion_complete_query]