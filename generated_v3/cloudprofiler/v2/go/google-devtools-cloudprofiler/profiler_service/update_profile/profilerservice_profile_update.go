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

// [START cloudprofiler_v2_profilerservice_profile_update]

import (
	"bytes"
	"compress/gzip"
	"context"
	"fmt"
	"io"

	cloudprofiler "cloud.google.com/go/cloudprofiler/apiv2"
	cloudprofilerpb "cloud.google.com/go/cloudprofiler/apiv2/cloudprofilerpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateProfile updates metadata for an existing profile.
func updateProfile(ctx context.Context, w io.Writer, projectID string, profileID string) error {
	// Minimal valid pprof proto (SampleType and StringTable)
	pprofProto := []byte{
		0x0a, 0x04, 0x08, 0x01, 0x10, 0x02,
		0x0a, 0x04, 0x08, 0x03, 0x10, 0x04,
		0x32, 0x00,
		0x32, 0x07, 's', 'a', 'm', 'p', 'l', 'e', 's',
		0x32, 0x05, 'c', 'o', 'u', 'n', 't',
		0x32, 0x03, 'c', 'p', 'u',
		0x32, 0x0b, 'n', 'a', 'n', 'o', 's', 'e', 'c', 'o', 'n', 'd', 's',
	}
	var buf bytes.Buffer
	gw := gzip.NewWriter(&buf)
	if _, err := gw.Write(pprofProto); err != nil {
		return fmt.Errorf("gzip.Write: %w", err)
	}
	if err := gw.Close(); err != nil {
		return fmt.Errorf("gzip.Close: %w", err)
	}

	profile := &cloudprofilerpb.Profile{
		Name:        fmt.Sprintf("projects/%s/profiles/%s", projectID, profileID),
		ProfileType: cloudprofilerpb.ProfileType_CPU,
		Deployment: &cloudprofilerpb.Deployment{
			ProjectId: projectID,
			Target:    "example-service",
		},
		ProfileBytes: buf.Bytes(),
		Labels: map[string]string{
			"env": "staging",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := cloudprofiler.NewProfilerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewProfilerClient: %w", err)
	}
	defer client.Close()

	req := &cloudprofilerpb.UpdateProfileRequest{
		Profile:    profile,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateProfile(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateProfile: %w", err)
	}

	fmt.Fprintf(w, "Updated profile: %s\n", resp.GetName())
	return nil
}

// [END cloudprofiler_v2_profilerservice_profile_update]