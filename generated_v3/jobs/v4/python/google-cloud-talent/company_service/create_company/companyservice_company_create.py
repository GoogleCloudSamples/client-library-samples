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

# [START jobs_v4_companyservice_company_create]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.CompanyServiceClient()


def create_company(project_id: str, tenant_id: str) -> None:
    """Use the create_company method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant under which the company is created.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    company = talent_v4.Company(
        display_name="Acme Corporation",
        external_id="company_001",
    )

    try:
        response = client.create_company(parent=parent, company=company)
        print(f"Created company: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"External ID: {response.external_id}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the external ID is unique within the tenant: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateCompany request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_companyservice_company_create]