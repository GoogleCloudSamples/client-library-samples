// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START speech_v1_adaptation_customclass_update]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv1"
	"cloud.google.com/go/speech/apiv1/speechpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateCustomClass updates an existing custom class resource.
func updateCustomClass(ctx context.Context, w io.Writer, projectID string, locationID string, customClassID string) error {
	customClass := &speechpb.CustomClass{
		Name: fmt.Sprintf("projects/%s/locations/%s/customClasses/%s", projectID, locationID, customClassID),
		Items: []*speechpb.CustomClass_ClassItem{
			{Value: "COMMERCIAL"},
			{Value: "RESIDENTIAL"},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"items"},
	}

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-speech.googleapis.com:443", locationID)))
	}

	client, err := speech.NewAdaptationClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewAdaptationClient failed: %w", err)
	}
	defer client.Close()

	req := &speechpb.UpdateCustomClassRequest{
		CustomClass: customClass,
		UpdateMask:  updateMask,
	}

	updatedClass, err := client.UpdateCustomClass(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateCustomClass: %w", err)
	}

	fmt.Fprintf(w, "Updated custom class: %s\n", updatedClass.GetName())
	return nil
}

// [END speech_v1_adaptation_customclass_update]