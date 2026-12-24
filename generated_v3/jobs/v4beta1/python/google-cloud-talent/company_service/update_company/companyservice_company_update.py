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

# [START jobs_v4beta1_companyservice_company_update]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1
from google.protobuf import field_mask_pb2


def update_company(project_id: str, tenant_id: str, company_id: str) -> None:
    """Updates an existing company.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The tenant ID under which the company exists.
        company_id: The server-generated company ID, obtained from a previous create or list operation.
    """
    client = talent_v4beta1.CompanyServiceClient()

    company_name = f"projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"
    company = talent_v4beta1.Company(
        name=company_name,
        display_name="Updated Company Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    request = talent_v4beta1.UpdateCompanyRequest(
        company=company,
        update_mask=update_mask,
    )

    try:
        response = client.update_company(request=request)
        print(f"Updated company: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCompany request failed for company {company_id} in tenant {tenant_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_companyservice_company_update]