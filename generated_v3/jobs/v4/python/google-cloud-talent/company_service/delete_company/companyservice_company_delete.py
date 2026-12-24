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

# [START jobs_v4_companyservice_company_delete]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.CompanyServiceClient()


def delete_company(project_id: str, tenant_id: str, company_id: str) -> None:
    """Use the delete_company method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The tenant ID under which the company exists, read from an existing tenant.
        company_id: The server-generated ID of the company to delete, read from an existing company.
    """
    name = f"projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"

    try:
        client.delete_company(name=name)
        print(f"Deleted company: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteCompany request failed for company {company_id} under tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_companyservice_company_delete]