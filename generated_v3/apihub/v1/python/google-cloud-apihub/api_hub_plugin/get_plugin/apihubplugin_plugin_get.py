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

# [START apihub_v1_apihubplugin_plugin_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubPluginClient(transport="rest")


def get_plugin(project_id: str, location_id: str, plugin_id: str) -> None:
    """Retrieves details of an API Hub plugin.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the API Hub instance and plugin reside (for example, 'us-central1').
        plugin_id: The ID of the plugin to retrieve. This is either caller-chosen upon creation or a system-defined plugin identifier.
    """
    name = f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}"

    request = apihub_v1.GetPluginRequest(name=name)

    try:
        response = client.get_plugin(request=request)
        print(f"Plugin name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get plugin {plugin_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_plugin_get]