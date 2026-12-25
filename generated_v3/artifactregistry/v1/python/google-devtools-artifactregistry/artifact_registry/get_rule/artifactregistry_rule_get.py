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

# [START artifactregistry_v1_artifactregistry_rule_get]
import sys

from google.api_core import exceptions
from google.cloud import artifactregistry_v1

client = artifactregistry_v1.ArtifactRegistryClient()


def get_rule(
    project_id: str, location_id: str, repository_id: str, rule_id: str
) -> None:
    """Use the get_rule method to retrieve details of a repository rule.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the repository.
        repository_id: The ID of the Artifact Registry repository.
        rule_id: The ID of the rule.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/rules/{rule_id}"
    )

    request = artifactregistry_v1.GetRuleRequest(name=name)

    try:
        response = client.get_rule(request=request)
        print(f"Retrieved rule: {response.name}")
        print(f"Rule action: {response.action}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetRule request failed for rule {rule_id} in repository "
            f"{repository_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_rule_get]