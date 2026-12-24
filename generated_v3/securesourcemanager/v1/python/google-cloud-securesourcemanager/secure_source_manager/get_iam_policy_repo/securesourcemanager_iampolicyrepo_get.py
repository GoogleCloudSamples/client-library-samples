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

# [START securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]
import sys

import google.api_core.client_options
import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_iam_policy_repo(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Gets the IAM policy for a repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located
          (for example, "us-central1").
        repository_id: The caller-chosen ID of the repository. Must be 4-63
          characters containing lowercase letters, numbers, and hyphens.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = google.api_core.client_options.ClientOptions(
            api_endpoint=f"securesourcemanager.{location_id}.rep.googleapis.com"
        )
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options=client_options
    )

    resource = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    try:
        policy = client.get_iam_policy_repo(resource=resource)
        print(f"Retrieved IAM policy for: {resource}")
        print(f"Policy version: {policy.version}")
        for binding in policy.bindings:
            print(f"Role: {binding.role}")
            print(f"Members: {', '.join(binding.members)}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get IAM policy for repository {repository_id} "
            f"in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]