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

# [START containeranalysis_v1_grafeas_note_update]
import sys

import google.api_core.exceptions
from google.cloud.devtools import containeranalysis_v1
from google.protobuf import field_mask_pb2
from grafeas import grafeas_v1


def update_note(project_id: str, note_id: str) -> None:
    """Updates the short description of an existing Grafeas note.

    Args:
        project_id: The Google Cloud project ID of the note provider.
        note_id: The ID of the note to update.
    """
    client = containeranalysis_v1.ContainerAnalysisClient().get_grafeas_client()
    name = f"projects/{project_id}/notes/{note_id}"
    note = grafeas_v1.Note(short_description="Updated note description")
    update_mask = field_mask_pb2.FieldMask(paths=["short_description"])

    try:
        response = client.update_note(
            name=name,
            note=note,
            update_mask=update_mask,
        )
        print(f"Updated note: {response.name}")
        print(f"Short description: {response.short_description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update note {note_id} in project {project_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_note_update]