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

# [START sqladmin_v1beta4_sqlinstancesservice_servercertificates_list]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def list_server_certificates(instance_id: str, project: str) -> None:
    """Lists all server CA certificates for a Cloud SQL instance.

    Args:
        instance_id: The Cloud SQL instance ID.
        project: The Google Cloud project ID where the Cloud SQL instance is located.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesListServerCertificatesRequest(
        instance=instance_id,
        project=project,
    )

    try:
        response = client.list_server_certificates(request=request)
        print(f"Active version: {response.active_version}")
        for cert in response.server_certs:
            print(f"Common name: {cert.common_name}")
            print(f"Expiration time: {cert.expiration_time}")
            print(f"SHA1 fingerprint: {cert.sha1_fingerprint}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list server certificates for project={project} instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_servercertificates_list]