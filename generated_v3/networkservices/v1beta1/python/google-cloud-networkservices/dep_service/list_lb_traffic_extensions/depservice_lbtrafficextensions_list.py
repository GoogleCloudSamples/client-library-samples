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

# [START networkservices_v1beta1_depservice_lbtrafficextensions_list]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1

client = network_services_v1beta1.DepServiceClient()


def list_lb_traffic_extensions(project_id: str, location_id: str) -> None:
    """List Load Balancer traffic extensions in a specified location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region or 'global') where the LbTrafficExtension resources are located (for example, 'global' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_services_v1beta1.ListLbTrafficExtensionsRequest(
        parent=parent,
    )

    try:
        response = client.list_lb_traffic_extensions(request=request)
        for extension in response:
            print(f"Traffic extension name: {extension.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list lb traffic extensions for project_id={project_id} location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1beta1_depservice_lbtrafficextensions_list]