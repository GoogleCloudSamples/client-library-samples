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

# [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]
import sys

import google.api_core.exceptions
from google.cloud import gdchardwaremanagement_v1alpha

client = gdchardwaremanagement_v1alpha.GDCHardwareManagementClient()


def get_comment(
    project_id: str, location_id: str, order_id: str, comment_id: str
) -> None:
    """Retrieves a comment on an order.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud location ID (for example, 'us-central1').
        order_id: ID of the order containing the comment.
        comment_id: ID of the comment to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/orders/{order_id}/comments/{comment_id}"

    try:
        response = client.get_comment(name=name)
        print(f"Retrieved comment: {response.name}")
        print(f"Comment text: {response.text}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetComment request failed for comment {comment_id} on order {order_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]