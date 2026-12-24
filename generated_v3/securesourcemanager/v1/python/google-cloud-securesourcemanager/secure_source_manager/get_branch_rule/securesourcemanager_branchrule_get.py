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

# [START securesourcemanager_v1_securesourcemanager_branchrule_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_branch_rule(
    project_id: str, location_id: str, repository_id: str, branch_rule_id: str
) -> None:
    """Retrieve a Secure Source Manager branch rule.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        repository_id: The caller-specified ID of the repository containing the branch rule (for example, 'example-repository-id').
        branch_rule_id: The caller-specified ID of the branch rule to retrieve (for example, 'example-branchrule-id').
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/branchRules/{branch_rule_id}"

    request = securesourcemanager_v1.GetBranchRuleRequest(
        name=name,
    )

    try:
        response = client.get_branch_rule(request=request)
        print(f"Branch rule: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Disabled: {response.disabled}")
        print(f"Include pattern: {response.include_pattern}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to retrieve branch rule {branch_rule_id} in repository {repository_id} "
            f"(project_id={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_branchrule_get]