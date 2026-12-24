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

# [START securesourcemanager_v1_securesourcemanager_repository_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_repository(location_id: str, repository_id: str, project_id: str) -> None:
    """Retrieves metadata for a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the repository is located (for example, 'us-central1').
        repository_id: The ID of the repository to retrieve. This is a caller-specified identifier consisting of 4-63 characters matching /[a-z][0-9]-/.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={"api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"}
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    request = securesourcemanager_v1.GetRepositoryRequest(name=name)

    try:
        response = client.get_repository(request=request)
        print(f"Repository name: {response.name}")
        print(f"Repository create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve repository {repository_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_repository_get]