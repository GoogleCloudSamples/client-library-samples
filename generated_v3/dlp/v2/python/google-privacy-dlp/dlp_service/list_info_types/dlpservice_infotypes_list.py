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

# [START dlp_v2_dlpservice_infotypes_list]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def list_info_types(location_id: str) -> None:
    """Lists built-in infoTypes supported by Sensitive Data Protection.

    Args:
        location_id: The Google Cloud region or 'global' to list supported infoTypes for.
    """
    parent = f"locations/{location_id}"

    request = dlp_v2.ListInfoTypesRequest(
        parent=parent,
    )

    try:
        response = client.list_info_types(request=request)
        for info_type in response.info_types:
            print(f"Name: {info_type.name}, Display Name: {info_type.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListInfoTypes request failed for location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dlp_v2_dlpservice_infotypes_list]