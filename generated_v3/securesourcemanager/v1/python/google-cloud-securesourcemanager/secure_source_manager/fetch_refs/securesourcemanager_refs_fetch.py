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

# [START securesourcemanager_v1_securesourcemanager_fetch_refs]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def fetch_refs(location_id: str, repository_id: str, project_id: str) -> None:
    """Fetches git references from a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        repository_id: ID of the Repository (for example, 'example-repository-id').
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    repository = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    request = securesourcemanager_v1.FetchRefsRequest(
        repository=repository,
    )

    try:
        response = client.fetch_refs(request=request)
        for ref in response:
            print(f"Reference: {ref.name}, Target: {ref.target}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to fetch refs for project_id={project_id} "
            f"location_id={location_id} repository_id={repository_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_fetch_refs]