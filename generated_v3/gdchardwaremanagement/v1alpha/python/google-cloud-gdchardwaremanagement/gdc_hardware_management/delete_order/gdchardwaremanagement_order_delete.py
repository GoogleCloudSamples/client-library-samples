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

# [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]
import sys

import google.api_core.exceptions
from google.cloud import gdchardwaremanagement_v1alpha

client = gdchardwaremanagement_v1alpha.GDCHardwareManagementClient()


def delete_order(project_id: str, location_id: str, order_id: str) -> None:
    """Deletes an order resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the order is located (for example, 'us-central1').
        order_id: The ID of the order. Read this from an existing order, or specify the identifier assigned when created.
    """
    name = f"projects/{project_id}/locations/{location_id}/orders/{order_id}"

    try:
        # DeleteOrder is a long-running operation; wait for it to complete.
        operation = client.delete_order(name=name)
        operation.result()
        print(f"Deleted order: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteOrder request failed for order {order_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]