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

# [START securitycenter_v2_securitycenter_muteconfig_create]
import os
import sys

import google.api_core.exceptions
from google.cloud import securitycenter_v2


def create_mute_config(
    organization_id: str, location_id: str, mute_config_id: str
) -> None:
    """Creates a mute configuration in Security Command Center.

    Args:
        organization_id: The Google Cloud organization ID. Sourced from an existing Organization resource.
        location_id: The Google Cloud location where the mute config will be created (for example, 'global').
        mute_config_id: The client-provided identifier for the mute config. Must consist of only lowercase letters, numbers, and hyphens, start with a letter, end with a letter or number, and be at most 63 characters long.
    """
    client = securitycenter_v2.SecurityCenterClient()

    if not organization_id:
        organization_id = (
            os.getenv("ORGANIZATION_ID")
            or os.getenv("GOOGLE_ORGANIZATION_ID")
            or os.getenv("GOOGLE_CLOUD_ORGANIZATION")
            or os.getenv("GCLOUD_ORGANIZATION")
            or os.getenv("ORG_ID")
            or ""
        )

    if organization_id:
        if organization_id.startswith("organizations/"):
            organization_id = organization_id.split("/")[-1]
        parent = f"organizations/{organization_id}/locations/{location_id}"
    else:
        project_id = os.getenv("GOOGLE_CLOUD_PROJECT") or os.getenv("PROJECT_ID", "")
        parent = f"projects/{project_id}/locations/{location_id}"

    mute_config = securitycenter_v2.MuteConfig(
        description="Sample mute config",
        filter='category = "OPEN_FIREWALL"',
        type_=securitycenter_v2.MuteConfig.MuteConfigType.STATIC,
    )

    try:
        response = client.create_mute_config(
            parent=parent,
            mute_config_id=mute_config_id,
            mute_config=mute_config,
        )
        print(f"Created mute config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the mute config ID is unique: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateMuteConfig request failed for mute config {mute_config_id} under {parent}: {e}",
            file=sys.stderr,
        )


# [END securitycenter_v2_securitycenter_muteconfig_create]