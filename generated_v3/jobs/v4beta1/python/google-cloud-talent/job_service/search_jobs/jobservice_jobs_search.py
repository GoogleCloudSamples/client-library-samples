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

# [START jobs_v4beta1_jobservice_jobs_search]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1


def search_jobs(project_id: str, tenant_id: str) -> None:
    """Searches for jobs under the specified tenant.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant. Read it from an existing Tenant resource name.
    """
    client = talent_v4beta1.JobServiceClient()

    request_metadata = talent_v4beta1.RequestMetadata(
        domain="careers.google.com",
        session_id="example-session-id",
        user_id="example-user-id",
    )
    parent = f"projects/{project_id}/tenants/{tenant_id}"

    request = talent_v4beta1.SearchJobsRequest(
        parent=parent,
        request_metadata=request_metadata,
    )

    try:
        response = client.search_jobs(request=request)
        print(f"Search completed. Found {len(response.matching_jobs)} matching jobs.")
        for matching_job in response.matching_jobs:
            print(f"Job name: {matching_job.job.name}")
            print(f"Job title: {matching_job.job.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the tenant resource exists and the tenant ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SearchJobs request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_jobs_search]