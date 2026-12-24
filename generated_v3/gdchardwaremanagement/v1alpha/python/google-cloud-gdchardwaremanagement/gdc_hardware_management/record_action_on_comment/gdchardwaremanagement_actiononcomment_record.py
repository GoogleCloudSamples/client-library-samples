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

# [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_record_action_on_comment]
import sys

import google.api_core.exceptions
from google.cloud import gdchardwaremanagement_v1alpha

client = gdchardwaremanagement_v1alpha.GDCHardwareManagementClient()


def record_action_on_comment(
    project_id: str, location_id: str, order_id: str, comment_id: str
) -> None:
    """Records an action on a comment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the resources are hosted.
        order_id: The ID of the order. Sourced from an existing order.
        comment_id: The ID of the comment. Sourced from an existing comment on the order.
    """
    action_type = (
        gdchardwaremanagement_v1alpha.RecordActionOnCommentRequest.ActionType.READ
    )
    name = f"projects/{project_id}/locations/{location_id}/orders/{order_id}/comments/{comment_id}"

    request = gdchardwaremanagement_v1alpha.RecordActionOnCommentRequest(
        name=name,
        action_type=action_type,
    )

    try:
        response = client.record_action_on_comment(request=request)
        print(f"Recorded action on comment: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RecordActionOnComment request failed for comment {comment_id} "
            f"in order {order_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_record_action_on_comment]