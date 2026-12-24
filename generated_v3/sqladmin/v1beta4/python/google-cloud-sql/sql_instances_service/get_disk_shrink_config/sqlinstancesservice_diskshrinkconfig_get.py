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

# [START sqladmin_v1beta4_sqlinstancesservice_diskshrinkconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def get_disk_shrink_config(project: str, instance_id: str) -> None:
    """Retrieves the disk shrink configuration for a Cloud SQL instance.

    Args:
        project: The project identifier.
        instance_id: The instance identifier.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesGetDiskShrinkConfigRequest(
        project=project,
        instance=instance_id,
    )

    try:
        response = client.get_disk_shrink_config(request=request)
        print(f"Kind: {response.kind}")
        if response.message:
            print(f"Message: {response.message}")
        print(f"Minimal target size: {response.minimal_target_size_gb} GB")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get disk shrink config for project={project} instance_id={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_diskshrinkconfig_get]