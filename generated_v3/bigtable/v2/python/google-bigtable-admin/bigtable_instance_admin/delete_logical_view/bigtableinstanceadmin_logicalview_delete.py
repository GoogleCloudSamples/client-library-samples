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

# [START bigtable_v2_bigtableinstanceadmin_logicalview_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def delete_logical_view(
    project_id: str, instance_id: str, logical_view_id: str
) -> None:
    """Deletes a logical view from a Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID containing the Bigtable instance.
        instance_id: The ID of the Bigtable instance containing the logical view.
        logical_view_id: The ID of the logical view to delete.
    """
    name = (
        f"projects/{project_id}/instances/{instance_id}/"
        f"logicalViews/{logical_view_id}"
    )

    try:
        client.delete_logical_view(name=name)
        print(f"Deleted logical view: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete logical view {logical_view_id} in "
            f"project {project_id}, instance {instance_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END bigtable_v2_bigtableinstanceadmin_logicalview_delete]