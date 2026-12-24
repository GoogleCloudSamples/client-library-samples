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

# [START dlp_v2_dlpservice_storedinfotype_create]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2


def create_stored_info_type(project_id: str, stored_info_type_id: str) -> None:
    """Creates a stored infoType configuration for a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        stored_info_type_id: Identifier for the stored infoType (for example,
          'example-stored-info-type').
    """
    client = dlp_v2.DlpServiceClient()
    parent = f"projects/{project_id}"

    # Configure the stored infoType using a regular expression pattern.
    config = dlp_v2.StoredInfoTypeConfig(
        display_name="GitHub Personal Access Token",
        description="Matches GitHub personal access tokens",
        regex=dlp_v2.CustomInfoType.Regex(pattern=r"ghp_[a-zA-Z0-9]{36}"),
    )

    try:
        response = client.create_stored_info_type(
            request={
                "parent": parent,
                "config": config,
                "stored_info_type_id": stored_info_type_id,
            }
        )
        print(f"Created stored infoType: {response.name}")
        version = response.current_version
        if version and version.create_time:
            print(f"Creation Date: {version.create_time}")
        if version and version.config and version.config.display_name:
            print(f"Display Name: {version.config.display_name}")
        if version and version.state:
            print(f"State: {version.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create stored infoType for project_id={project_id} "
            f"stored_info_type_id={stored_info_type_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dlp_v2_dlpservice_storedinfotype_create]