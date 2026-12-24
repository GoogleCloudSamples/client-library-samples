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

# [START securesourcemanager_v1_securesourcemanager_fetch_blob]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def fetch_blob(location_id: str, repository_id: str, sha: str, project_id: str) -> None:
    """Fetches a blob from a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager repository is hosted (for example, 'us-central1').
        repository_id: The ID of the repository containing the blob.
        sha: The SHA-1 hash of the blob to retrieve.
        project_id: The Google Cloud project ID containing the Secure Source Manager repository.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")

    repository = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    request = securesourcemanager_v1.FetchBlobRequest(
        repository=repository,
        sha=sha,
    )

    try:
        response = client.fetch_blob(request=request)
        print(f"Blob Content Length: {len(response.content)}")
        print(f"Blob SHA: {response.sha}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to fetch blob for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, sha={sha}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_fetch_blob]