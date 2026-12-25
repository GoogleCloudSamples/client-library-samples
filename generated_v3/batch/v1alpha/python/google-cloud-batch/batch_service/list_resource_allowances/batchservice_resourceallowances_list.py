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

# [START batch_v1alpha_batchservice_resourceallowances_list]
import sys

import google.api_core.exceptions
from google.cloud import batch_v1alpha

client = batch_v1alpha.BatchServiceClient()


def list_resource_allowances(project_id: str, location_id: str) -> None:
    """Lists Batch resource allowances in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region, such as us-central1.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = batch_v1alpha.ListResourceAllowancesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_resource_allowances(request=request)
        count = 0
        for resource_allowance in page_result:
            count += 1
            print(f"Create Time: {resource_allowance.create_time}")
            print(f"Name: {resource_allowance.name}")
            print(f"UID: {resource_allowance.uid}")
        print(f"Listed {count} resource allowance(s) in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list resource allowances for project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END batch_v1alpha_batchservice_resourceallowances_list]