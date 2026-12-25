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

# [START clouderrorreporting_v1beta1_errorgroupservice_group_get]
import sys

import google.api_core.exceptions
from google.cloud import errorreporting_v1beta1

client = errorreporting_v1beta1.ErrorGroupServiceClient()


def get_group(project_id: str, group_id: str) -> None:
    """Retrieve error group details by resource name.

    Args:
        project_id: The Google Cloud project ID.
        group_id: The server-generated ID of the error group to retrieve.
    """
    group_name = f"projects/{project_id}/groups/{group_id}"

    try:
        response = client.get_group(group_name=group_name)
        print(f"Group ID: {response.group_id}")
        print(f"Group name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get error group {group_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END clouderrorreporting_v1beta1_errorgroupservice_group_get]