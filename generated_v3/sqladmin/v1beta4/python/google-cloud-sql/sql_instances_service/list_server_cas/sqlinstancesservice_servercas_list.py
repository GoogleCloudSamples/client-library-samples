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

# [START sqladmin_v1beta4_sqlinstancesservice_servercas_list]
import sys

from google.api_core import exceptions
from google.cloud import sqladmin_v1beta4


def list_server_cas(project_id: str, instance_id: str) -> None:
    """Lists server CA certificates for a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    project_name = project_id
    request = sqladmin_v1beta4.SqlInstancesListServerCasRequest(
        project=project_name,
        instance=instance_id,
    )

    try:
        response = client.list_server_cas(request=request)
        print(f"Active certificate version: {response.active_version}")
        for cert in response.certs:
            print(f"Certificate SHA1 fingerprint: {cert.sha1_fingerprint}")
            print(f"Common name: {cert.common_name}")
            print(f"Expiration time: {cert.expiration_time}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list server CAs for project_id={project_id} "
            f"instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_servercas_list]