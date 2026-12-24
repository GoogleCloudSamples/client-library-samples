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

# [START servicemanagement_v1_servicemanager_service_delete]
import sys

import google.api_core.exceptions
from google.cloud import servicemanagement_v1

client = servicemanagement_v1.ServiceManagerClient()


def delete_service(service_id: str) -> None:
    """Use the delete_service method

    Args:
        service_id: The name of the managed service to delete.
    """
    try:
        request = servicemanagement_v1.DeleteServiceRequest(
            service_name=service_id,
        )
        operation = client.delete_service(request=request)
        operation.result()
        print(f"Deleted service: {service_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteService request failed for service {service_id}: {exc}",
            file=sys.stderr,
        )
# [END servicemanagement_v1_servicemanager_service_delete]