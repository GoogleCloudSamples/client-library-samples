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

# [START networkconnectivity_v1_datatransferservice_multiclouddatatransfersupportedservice_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1


def get_multicloud_data_transfer_supported_service(
    project_id: str,
    location_id: str,
    multicloud_data_transfer_supported_service_id: str,
) -> None:
    """Retrieves a supported service for multicloud data transfer.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region identifier.
        multicloud_data_transfer_supported_service_id: The identifier of the
          Multicloud Data Transfer supported service (for example, 'big-query'
          or 'cloud-storage').
    """
    client = networkconnectivity_v1.DataTransferServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferSupportedServices/{multicloud_data_transfer_supported_service_id}"
    )

    request = (
        networkconnectivity_v1.GetMulticloudDataTransferSupportedServiceRequest(
            name=name
        )
    )

    try:
        response = client.get_multicloud_data_transfer_supported_service(
            request=request
        )
    except google.api_core.exceptions.GoogleAPIError as err:
        print(
            f"error: failed to get supported service {multicloud_data_transfer_supported_service_id} "
            f"in project {project_id} location {location_id}: {err}",
            file=sys.stderr,
        )
        raise

    print(f"Supported service name: {response.name}")
    for config in response.service_configs:
        print(f"Eligibility criteria: {config.eligibility_criteria.name}")


# [END networkconnectivity_v1_datatransferservice_multiclouddatatransfersupportedservice_get]