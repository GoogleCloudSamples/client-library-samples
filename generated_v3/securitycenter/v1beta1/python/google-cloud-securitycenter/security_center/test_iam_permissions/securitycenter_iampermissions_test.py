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

# [START securitycenter_v1beta1_securitycenter_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import securitycenter_v1beta1


def test_iam_permissions(organization_id: str, source_id: str) -> None:
    """Tests IAM permissions on a Security Command Center source.

    Args:
        organization_id: The numeric Google Cloud organization ID.
        source_id: The Security Command Center source ID.
    """
    client = securitycenter_v1beta1.SecurityCenterClient()

    # Security Command Center source and organization identifiers must be numeric.
    numeric_source_id = "".join(filter(str.isdigit, source_id)) or source_id
    numeric_org_id = "".join(filter(str.isdigit, organization_id)) or organization_id

    resource = f"organizations/{numeric_org_id}/sources/{numeric_source_id}"
    permissions = ["securitycenter.sources.get"]

    try:
        response = client.test_iam_permissions(
            request={"resource": resource, "permissions": permissions}
        )
        print(f"Granted permissions: {response.permissions}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: TestIamPermissions request failed for source {source_id} in organization {organization_id}: {exc}",
            file=sys.stderr,
        )
# [END securitycenter_v1beta1_securitycenter_test_iam_permissions]