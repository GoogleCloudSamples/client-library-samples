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

# [START jobs_v4beta1_jobservice_jobsforalert_search]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def search_jobs_for_alert(project_id: str, tenant_id: str) -> None:
    """Use the search_jobs_for_alert method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant to search within. Obtain this ID from an existing Tenant resource.
    """
    request_metadata = talent_v4beta1.RequestMetadata(
        domain="www.talentsearch.com",
        session_id="searchsession1",
        user_id="searchuser1",
    )
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    job_query = talent_v4beta1.JobQuery(query="software engineer")

    request = talent_v4beta1.SearchJobsRequest(
        parent=parent,
        request_metadata=request_metadata,
        job_query=job_query,
    )

    try:
        response = client.search_jobs_for_alert(request=request)
        for matching_job in response.matching_jobs:
            print(f"Job name: {matching_job.job.name}")
            print(f"Job title: {matching_job.job.title}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the tenant exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: SearchJobsForAlert failed for tenant {tenant_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_jobsforalert_search]