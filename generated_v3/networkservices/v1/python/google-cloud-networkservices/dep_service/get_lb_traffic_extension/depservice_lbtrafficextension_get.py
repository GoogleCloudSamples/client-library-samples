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

# [START networkservices_v1_depservice_lbtrafficextension_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.DepServiceClient()


def get_lb_traffic_extension(
    project_id: str, location_id: str, lb_traffic_extension_id: str
) -> None:
    """Use the get_lb_traffic_extension method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or 'global') where the LbTrafficExtension is located.
        lb_traffic_extension_id: The caller-chosen identifier of the LbTrafficExtension to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/lbTrafficExtensions/{lb_traffic_extension_id}"

    try:
        response = client.get_lb_traffic_extension(name=name)
        print(f"Retrieved LB traffic extension: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetLbTrafficExtension request failed for {lb_traffic_extension_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )


# [END networkservices_v1_depservice_lbtrafficextension_get]