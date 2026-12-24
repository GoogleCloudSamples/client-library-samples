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

# [START securesourcemanager_v1_securesourcemanager_close_pull_request]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def close_pull_request(
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    project_id: str,
) -> None:
    """Closes an open pull request in a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the repository is located
          (for example, 'us-central1').
        repository_id: ID of the Repository (for example,
          'example-repository-id').
        pull_request_id: The server-generated ID of the PullRequest (for
          example, '1').
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/pullRequests/{pull_request_id}"
    )

    try:
        operation = client.close_pull_request(name=name)
        response = operation.result()
        print(f"Closed pull request: {response.name}")
        print(f"Title: {response.title}")
        print(f"Created: {response.create_time}")
        print(f"Close time: {response.close_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to close pull request {pull_request_id} in "
            f"repository {repository_id} (project={project_id}, "
            f"location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_close_pull_request]