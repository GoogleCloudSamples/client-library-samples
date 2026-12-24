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

# [START dataform_v1beta1_dataform_releaseconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def create_release_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    release_config_id: str,
) -> None:
    """Use the create_release_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located.
        repository_id: The ID of the existing Dataform repository.
        release_config_id: The caller-chosen ID to use for the release config.
    """
    release_config = dataform_v1beta1.ReleaseConfig(git_commitish="main")
    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    try:
        response = client.create_release_config(
            parent=parent,
            release_config=release_config,
            release_config_id=release_config_id,
        )
        print(f"Created release config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            "Error: Verify that the release config ID is unique within the repository: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateReleaseConfig request failed for release config "
            f"{release_config_id} in repository {repository_id} "
            f"(location: {location_id}, project: {project_id}): {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_releaseconfig_create]