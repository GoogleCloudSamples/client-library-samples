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

# [START dataplex_v1_dataplexservice_task_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1


def create_task(
    location_id: str,
    lake_id: str,
    task_id: str,
    project_id: str,
    service_account: str,
) -> None:
    """Create a Dataplex task in an existing lake.

    Args:
        location_id: The Google Cloud region where the Dataplex lake is located (for example, 'us-central1').
        lake_id: The ID of the existing Dataplex lake.
        task_id: A caller-chosen unique identifier for the task within the lake.
        project_id: The Google Cloud project ID.
        service_account: The service account email used to execute the task.
    """
    client = dataplex_v1.DataplexServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}"
    task = dataplex_v1.Task(
        trigger_spec=dataplex_v1.Task.TriggerSpec(
            type_=dataplex_v1.Task.TriggerSpec.Type.ON_DEMAND,
        ),
        execution_spec=dataplex_v1.Task.ExecutionSpec(
            args={
                "TASK_ARGS": f"--output_location, gs://{project_id}-dataplex",
            },
            service_account=service_account,
        ),
        spark=dataplex_v1.Task.SparkTaskConfig(
            sql_script="SELECT 1;",
        ),
    )

    try:
        operation = client.create_task(
            parent=parent,
            task_id=task_id,
            task=task,
        )
        response = operation.result()
        print(f"Task created: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create task task_id={task_id} lake_id={lake_id} "
            f"location={location_id} project_id={project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_task_create]