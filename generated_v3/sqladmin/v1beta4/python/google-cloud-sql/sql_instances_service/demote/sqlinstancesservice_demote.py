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

# [START sqladmin_v1beta4_sqlinstancesservice_demote]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def demote(
    project: str,
    instance_id: str,
    source_representative_instance_name: str = "example-source-instance",
) -> None:
    """Demotes a standalone Cloud SQL instance to a read replica for an external server.

    Args:
        project: The ID of the Google Cloud project that contains the instance.
        instance_id: The Cloud SQL instance ID.
        source_representative_instance_name: The name of the source representation
            instance for the external primary server.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesDemoteRequest(
        demote_context=sqladmin_v1beta4.DemoteContext(
            source_representative_instance_name=source_representative_instance_name
        )
    )

    request = sqladmin_v1beta4.SqlInstancesDemoteRequest(
        project=project,
        instance=instance_id,
        body=body,
    )

    try:
        response = client.demote(request=request)
        print(f"Operation name: {response.name}")
        print(f"Demote operation status: {response.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to demote Cloud SQL instance '{instance_id}' in project '{project}': {error}",
            file=sys.stderr,
        )
        raise


# [END sqladmin_v1beta4_sqlinstancesservice_demote]