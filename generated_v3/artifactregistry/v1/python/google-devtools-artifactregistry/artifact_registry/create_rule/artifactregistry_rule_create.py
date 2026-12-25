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

# [START artifactregistry_v1_artifactregistry_rule_create]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1

client = artifactregistry_v1.ArtifactRegistryClient()


def create_rule(project_id: str, location_id: str, repository_id: str, rule_id: str) -> None:
    """Use the create_rule method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Artifact Registry repository location or region.
        repository_id: The Artifact Registry repository ID.
        rule_id: The caller-specified identifier for the rule. Must begin with a letter and contain only lowercase letters and digits.
    """
    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    rule = artifactregistry_v1.Rule(
        action=artifactregistry_v1.Rule.Action.DENY,
        operation=artifactregistry_v1.Rule.Operation.DOWNLOAD,
    )

    try:
        response = client.create_rule(
            parent=parent,
            rule=rule,
            rule_id=rule_id,
        )
        print(f"Created rule: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the rule identifier is unique within the repository: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the target repository exists and the resource identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateRule request failed for rule {rule_id} in repository {repository_id} (location {location_id}, project {project_id}): {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_rule_create]