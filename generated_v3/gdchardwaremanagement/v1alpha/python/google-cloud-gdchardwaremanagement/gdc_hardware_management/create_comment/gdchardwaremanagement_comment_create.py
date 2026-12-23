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

# [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_create]
import sys

import google.api_core.exceptions
from google.cloud import gdchardwaremanagement_v1alpha

client = gdchardwaremanagement_v1alpha.GDCHardwareManagementClient()


def create_comment(project_id: str, location_id: str, order_id: str) -> None:
    """Use the create_comment method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the order exists.
        order_id: The ID of the order to which the comment will be added. Read this from an existing order.
    """
    parent = f"projects/{project_id}/locations/{location_id}/orders/{order_id}"
    comment = gdchardwaremanagement_v1alpha.Comment(
        text="Site survey completed and ready for hardware delivery."
    )

    try:
        operation = client.create_comment(parent=parent, comment=comment)
        response = operation.result()
        print(f"Created comment: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateComment request failed for order {order_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_create]