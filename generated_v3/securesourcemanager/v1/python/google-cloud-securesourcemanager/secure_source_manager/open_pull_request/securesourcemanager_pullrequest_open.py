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

# [START securesourcemanager_v1_securesourcemanager_open_pull_request]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def open_pull_request(
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    project_id: str,
) -> None:
    """Opens a closed pull request in a repository.

    Args:
        location_id: The Google Cloud region where the repository is located.
        repository_id: The ID of the repository containing the pull request.
        pull_request_id: The server-generated numeric ID of the pull request.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/pullRequests/{pull_request_id}"
    )

    request = securesourcemanager_v1.OpenPullRequestRequest(name=name)

    try:
        operation = client.open_pull_request(request=request)
        response = operation.result()
        print(f"Pull request ID: {response.name}")
        print(f"Title: {response.title}")
        print(f"Creation date: {response.create_time}")
        print(f"Base ref: {response.base.ref}")
        print(f"Head ref: {response.head.ref}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to open pull request {pull_request_id} in repository "
            f"{repository_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_open_pull_request]