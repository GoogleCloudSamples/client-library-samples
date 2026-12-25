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

# [START eventarc_v1_eventarc_trigger_update]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1
from google.protobuf import field_mask_pb2

client = eventarc_v1.EventarcClient()


def update_trigger(project_id: str, location_id: str, trigger_id: str) -> None:
    """Updates the labels of an Eventarc trigger.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the trigger.
        trigger_id: The identifier of the Eventarc trigger.
    """
    trigger_name = client.trigger_path(project_id, location_id, trigger_id)
    trigger = eventarc_v1.Trigger(
        name=trigger_name,
        labels={"updated": "true"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_trigger(
            trigger=trigger,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Create time: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"Trigger name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update trigger {trigger_id!r} in project {project_id!r}, location {location_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END eventarc_v1_eventarc_trigger_update]