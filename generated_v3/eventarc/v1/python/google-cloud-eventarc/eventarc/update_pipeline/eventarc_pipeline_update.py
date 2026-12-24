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

# [START eventarc_v1_eventarc_pipeline_update]
import sys

from google.api_core import exceptions
from google.cloud import eventarc_v1
from google.protobuf import field_mask_pb2

client = eventarc_v1.EventarcClient()


def update_pipeline(project_id: str, location_id: str, pipeline_id: str) -> None:
    """Updates an existing Eventarc pipeline.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the pipeline is deployed.
        pipeline_id: The caller-chosen ID of the existing pipeline to update.
    """
    pipeline_name = (
        f"projects/{project_id}/locations/{location_id}/pipelines/{pipeline_id}"
    )

    pipeline = eventarc_v1.Pipeline(
        name=pipeline_name,
        display_name="Updated sample pipeline",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_pipeline(
            pipeline=pipeline,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated pipeline: {response.name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePipeline request failed for pipeline {pipeline_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END eventarc_v1_eventarc_pipeline_update]