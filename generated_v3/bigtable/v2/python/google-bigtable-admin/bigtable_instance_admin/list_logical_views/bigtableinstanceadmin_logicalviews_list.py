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

# [START bigtable_v2_bigtableinstanceadmin_logicalviews_list]
import sys

from google.api_core import exceptions
from google.cloud import bigtable_admin_v2


def list_logical_views(project_id: str, instance_id: str) -> None:
    """Lists logical views in a Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: The ID of the Bigtable instance (for example, 'example-instance-id').
    """
    client = bigtable_admin_v2.BigtableInstanceAdminClient()
    parent = f"projects/{project_id}/instances/{instance_id}"

    try:
        response = client.list_logical_views(parent=parent)
        count = 0
        for logical_view in response:
            print(f"Logical view name: {logical_view.name}")
            count += 1
        print(f"Listed {count} logical view(s) for instance {instance_id}.")
    except exceptions.ResourceExhausted as e:
        print(
            f"error: quota exceeded while listing logical views for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
    except exceptions.NotFound as e:
        print(
            f"error: instance not found for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list logical views for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtableinstanceadmin_logicalviews_list]