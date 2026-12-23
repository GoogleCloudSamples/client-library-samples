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

# [START securesourcemanager_v1_securesourcemanager_test_iam_permissions_repo]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def test_iam_permissions_repo(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Tests IAM permissions on a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID hosting the repository.
        location_id: The Google Cloud region where the repository is located (for example, us-central1).
        repository_id: The identifier of the repository to test permissions on.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options=ClientOptions(
            api_endpoint=f"securesourcemanager.{location_id}.rep.googleapis.com"
        )
    )
    permissions = [
        "securesourcemanager.repositories.get",
        "securesourcemanager.repositories.update",
    ]
    resource = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    try:
        response = client.test_iam_permissions_repo(
            request={
                "resource": resource,
                "permissions": permissions,
            }
        )
        print(f"Granted permissions: {list(response.permissions)}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to test IAM permissions on repository "
            f"(project_id={project_id}, location_id={location_id}, repository_id={repository_id}): {exc}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_test_iam_permissions_repo]