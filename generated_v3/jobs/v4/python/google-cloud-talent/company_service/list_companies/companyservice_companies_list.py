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

# [START jobs_v4_companyservice_companies_list]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.CompanyServiceClient()


def list_companies(project_id: str, tenant_id: str) -> None:
    """List companies under a tenant.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"

    request = talent_v4.ListCompaniesRequest(
        parent=parent,
    )

    try:
        response = client.list_companies(request=request)
        for company in response:
            print(f"Company name: {company.name}")
            print(f"Display name: {company.display_name}")
            print(f"External ID: {company.external_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the tenant exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCompanies request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_companyservice_companies_list]