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

# [START bigtable_v2_bigtableinstanceadmin_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def update_instance(project_id: str, instance_id: str) -> None:
    """Updates a Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID containing the Bigtable instance.
        instance_id: The ID of the Bigtable instance to update.
    """
    display_name = "Updated Instance Name"

    instance_name = f"projects/{project_id}/instances/{instance_id}"

    try:
        # Retrieve the existing instance to preserve current configuration
        instance = client.get_instance(name=instance_name)
        instance.display_name = display_name
        # Clear the output-only state field before updating
        instance.state = bigtable_admin_v2.Instance.State.STATE_NOT_KNOWN

        response = client.update_instance(request=instance)
        print(f"Updated instance: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the instance exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateInstance request failed for instance {instance_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigtable_v2_bigtableinstanceadmin_instance_update]