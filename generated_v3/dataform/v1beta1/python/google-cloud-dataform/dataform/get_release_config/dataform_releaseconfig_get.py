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

# [START dataform_v1beta1_dataform_releaseconfig_get]
import sys

from google.api_core import exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def get_release_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    release_config_id: str,
) -> None:
    """Retrieves a Dataform release configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform repository location or region.
        repository_id: The ID of the Dataform repository.
        release_config_id: The ID of the release config to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/releaseConfigs/{release_config_id}"
    )

    try:
        response = client.get_release_config(name=name)
        print(f"Retrieved release config: {response.name}")
        print(f"Git commitish: {response.git_commitish}")
    except exceptions.NotFound as e:
        print(
            "Error: Check that the release config exists and the identifier is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetReleaseConfig request failed for release config {release_config_id} "
            f"in repository {repository_id}, location {location_id}, project {project_id}: "
            f"{e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_releaseconfig_get]