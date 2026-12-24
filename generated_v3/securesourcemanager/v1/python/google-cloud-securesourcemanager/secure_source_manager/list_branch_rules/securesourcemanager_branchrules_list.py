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

# [START securesourcemanager_v1_securesourcemanager_branchrules_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def list_branch_rules(project_id: str, location_id: str, repository_id: str) -> None:
    """List branch rules for a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID hosting the repository.
        location_id: The Google Cloud region where the repository is hosted (for example, 'us-central1').
        repository_id: The repository identifier, consisting of 4-63 lowercase alphanumeric characters or hyphens.
    """
    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    request = securesourcemanager_v1.ListBranchRulesRequest(parent=parent)

    try:
        response = client.list_branch_rules(request=request)
        for branch_rule in response:
            print(f"Branch rule: {branch_rule.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list branch rules for project={project_id}, "
            f"location={location_id}, repository={repository_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_branchrules_list]