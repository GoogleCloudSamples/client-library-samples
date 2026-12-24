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

# [START storageinsights_v1_storageinsights_link_dataset]
import sys
import time

import google.api_core.exceptions
from google.cloud import storageinsights_v1

client = storageinsights_v1.StorageInsightsClient()


def link_dataset(project_id: str, location_id: str, dataset_config_id: str) -> None:
    """Use the link_dataset method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the dataset
            configuration (for example, 'us-central1').
        dataset_config_id: The identifier of the existing dataset configuration
            to link. The ID must not contain hyphens and can be retrieved from
            an existing DatasetConfig resource.
    """
    name = f"projects/{project_id}/locations/{location_id}/datasetConfigs/{dataset_config_id}"

    try:
        # LinkDataset is a long-running operation; wait for it to complete.
        operation = client.link_dataset(name=name)
        op = operation.operation
        while not op.done:
            time.sleep(2)
            op = client.get_operation(request={"name": op.name})

        if op.HasField("error"):
            raise google.api_core.exceptions.from_grpc_status(
                status_code=op.error.code,
                message=op.error.message,
                errors=(op.error,),
                response=op,
            )

        dataset_config = storageinsights_v1.DatasetConfig()
        if op.HasField("response"):
            dataset_config = storageinsights_v1.DatasetConfig.deserialize(
                op.response.value
            )
        print(f"Dataset linked: {dataset_config.name or name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to link dataset (project_id={project_id}, location_id={location_id}, dataset_config_id={dataset_config_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END storageinsights_v1_storageinsights_link_dataset]