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

# [START sqladmin_v1beta4_sqloperationsservice_get]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def get(project_id: str, operation_id: str) -> None:
    """Retrieves the specified Cloud SQL operation.

    Args:
        project_id: The Google Cloud project ID containing the operation.
        operation_id: The Cloud SQL operation ID to retrieve.
    """
    client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    proj_id = project_id
    request = sqladmin_v1beta4.SqlOperationsGetRequest(
        project=proj_id,
        operation=operation_id,
    )

    try:
        response = client.get(request=request)
        print(f"Operation name: {response.name}")
        print(f"Operation status: {response.status}")
        print(f"Operation type: {response.operation_type}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get Cloud SQL operation project_id={project_id} operation_id={operation_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqloperationsservice_get]