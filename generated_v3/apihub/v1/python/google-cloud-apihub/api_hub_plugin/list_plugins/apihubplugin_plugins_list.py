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

# [START apihub_v1_apihubplugin_plugins_list]
import sys

import google.api_core.exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import apihub_v1


def list_plugins(project_id: str, location_id: str) -> None:
    """List API Hub plugins in a specified project and location.

    Args:
        project_id: The Google Cloud project ID hosting the API Hub plugins.
        location_id: The Google Cloud region where the API Hub instance and
          plugins are hosted (for example, 'us-central1').
    """
    if location_id and location_id != "global":
        client_options = ClientOptions(
            api_endpoint=f"apihub.{location_id}.rep.googleapis.com"
        )
        client = apihub_v1.ApiHubPluginClient(
            transport="rest",
            client_options=client_options,
        )
    else:
        client = apihub_v1.ApiHubPluginClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.ListPluginsRequest(
        parent=parent,
    )

    try:
        response = client.list_plugins(request=request)
        count = 0
        for plugin in response:
            count += 1
            print(f"Plugin name: {plugin.name}")
            print(f"Display name: {plugin.display_name}")
            print(f"Plugin state: {plugin.state}")
        if count == 0:
            print(f"No plugins found in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to list plugins in project_id={project_id} "
            f"location_id={location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubplugin_plugins_list]