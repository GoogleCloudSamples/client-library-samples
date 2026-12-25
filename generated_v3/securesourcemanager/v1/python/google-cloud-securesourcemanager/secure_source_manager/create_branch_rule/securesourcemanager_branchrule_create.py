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

# [START securesourcemanager_v1_securesourcemanager_branchrule_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_branch_rule(
    branch_rule_id: str, project_id: str, location_id: str, repository_id: str
) -> None:
    """Create a branch rule in a Secure Source Manager repository.

    Args:
        branch_rule_id: The caller-specified ID to assign to the new branch rule.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is hosted (for example, 'us-central1').
        repository_id: The ID of the repository in which to create the branch rule.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")
    branch_rule = securesourcemanager_v1.BranchRule(
        include_pattern="main",
        require_pull_request=True,
    )
    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    try:
        operation = client.create_branch_rule(
            parent=parent,
            branch_rule=branch_rule,
            branch_rule_id=branch_rule_id,
        )
        print("Waiting for branch rule creation to complete...")
        response = operation.result()
        print(f"Created branch rule: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create branch rule {branch_rule_id} in repository {repository_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_branchrule_create]