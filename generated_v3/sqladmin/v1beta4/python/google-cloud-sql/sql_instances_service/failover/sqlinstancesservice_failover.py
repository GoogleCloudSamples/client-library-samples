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

# [START sqladmin_v1beta4_sqlinstancesservice_failover]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def failover(project_id: str, instance_id: str) -> None:
    """Fails over a high-availability Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance identifier.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    proj = project_id

    try:
        # Retrieve the target instance to get the current settings version.
        instance = client.get(
            request=sqladmin_v1beta4.SqlInstancesGetRequest(
                project=proj,
                instance=instance_id,
            )
        )
        current_settings_version = instance.settings.settings_version

        failover_context = sqladmin_v1beta4.FailoverContext(
            settings_version=current_settings_version,
            kind="sql#failoverContext",
        )
        body = sqladmin_v1beta4.InstancesFailoverRequest(
            failover_context=failover_context
        )

        operation = client.failover(
            request=sqladmin_v1beta4.SqlInstancesFailoverRequest(
                project=proj,
                instance=instance_id,
                body=body,
            )
        )

        print(f"Failover initiated for instance: {instance_id}")
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failover failed for project_id={project_id}, instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_failover]